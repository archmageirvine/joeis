package irvine.oeis.a006;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A006475 Number of 2-tournaments on n nodes.
 * @author Georg Fischer
 */
public class A006475 extends LambdaSequence {

  private static Z fixed(final int[] type) {
    // A cycle of even length >= 4 has a power containing two transpositions.
    // Two transpositions can exchange opposing teams, reversing the result.
    boolean swap = false;
    Z order = Z.ONE;
    for (final int len : type) {
      if ((len & 1) == 0) {
        if (swap || len != 2) {
          return Z.ZERO;
        }
        swap = true;
      }
      order = order.lcm(len);
    }
    // Count orbits of games under this cyclic group. Each orbit has two
    // consistent outcomes since no power can exchange opposing teams.
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(order).divisors()) {
      int players = 0;
      for (final int len : type) {
        if (d.mod(len) == 0) {
          players += len;
        }
      }
      Z games = Binomial.binomial(players, 4).multiply(3);
      if (swap && d.isOdd()) {
        // The two interchanged players may form one team.
        games = games.add(Binomial.binomial(players, 2));
      }
      total = total.add(games.multiply(Functions.PHI.z(order.divide(d))));
    }
    return Z.ONE.shiftLeft(total.divide(order).longValueExact());
  }

  /** Construct the sequence. */
  public A006475() {
    super(4, n -> {
      final IntegerPartition partitions = new IntegerPartition(Math.toIntExact(n));
      Z sum = Z.ZERO;
      int[] type;
      while ((type = partitions.next()) != null) {
        sum = sum.add(fixed(type).multiply(IntegerPartition.permCount(type)));
      }
      return sum.divide(Functions.FACTORIAL.z(n));
    });
  }
}

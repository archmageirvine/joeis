package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141834 Sum of the lengths of the cycles at a vertex of the complete graph K_n.
 * @author Gregory Morse
 */
public class A141834 extends LambdaSequence {

  /** Construct the sequence. */
  public A141834() {
    super(3, n -> new Q(Z.valueOf(2).subtract(Z.valueOf(2).multiply(n))).add(new Q(Z.valueOf(n).subtract(1).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1)))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), k -> new Q(1, Functions.FACTORIAL.z(k))))).toZ());
  }
}

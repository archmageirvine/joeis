package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324388 If n is a prime power (in A000961), then a(n) = n, otherwise a(n) is the greatest proper unitary divisor of n.
 * @author Gregory Morse
 */
public class A324388 extends LambdaSequence {

  /** Construct the sequence. */
  public A324388() {
    super(1, n -> {
      final Z[] powers = Jaguar.factor(n).makeUnitary().toZArray();
      return powers.length < 2 ? Z.valueOf(n) : Z.valueOf(n).divide(powers[0]);
    });
  }
}

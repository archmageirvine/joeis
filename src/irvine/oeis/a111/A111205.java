package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A111205 Nonsquare composite numbers k such that the difference between the closest squares surrounding k and k have a common divisor greater than 1.
 * @author Gregory Morse
 */
public class A111205 extends FilterSequence {

  /** Construct the sequence. */
  public A111205() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.abs().isProbablePrime()) && (!n.isSquare()) && (Functions.GCD.z(n, n.sqrt().multiply(2).add(1))
        .compareTo(Z.valueOf(1)) > 0));
  }
}

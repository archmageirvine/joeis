package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116022 n*phi(n)*phi(phi(n)) is a palindrome.
 * @author Gregory Morse
 */
public class A116022 extends FilterSequence {

  /** Construct the sequence. */
  public A116022() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.REVERSE.z(10, n.multiply(Functions.PHI.z(n))
        .multiply(Functions.PHI.z(Functions.PHI.z(n)))).equals(n.multiply(Functions.PHI.z(n))
        .multiply(Functions.PHI.z(Functions.PHI.z(n)))));
  }
}

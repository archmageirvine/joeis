package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367616 a(n) is the unique k such that n is a comma-child of k, or -1 if k does not exist.
 * @author Gregory Morse
 */
public class A367616 extends LambdaSequence {

  /** Construct the sequence. */
  public A367616() {
    super(1, n ->
      (Z.valueOf(n).subtract(Z.valueOf(Z.valueOf(n).toString().charAt(0) - '0')).subtract(Z.valueOf(n)
        .subtract(Z.valueOf(Z.valueOf(n).toString().charAt(0) - '0')).mod(Z.valueOf(10)).multiply(10))
        .compareTo(Z.ZERO) > 0) ? Z.valueOf(n)
        .subtract(Z.valueOf(Z.valueOf(n).toString().charAt(0) - '0')).subtract(Z.valueOf(n)
        .subtract(Z.valueOf(Z.valueOf(n).toString().charAt(0) - '0')).mod(Z.valueOf(10))
        .multiply(10)) : Z.valueOf(-1));
  }
}

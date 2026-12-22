package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A367612 Numbers that are the comma-child of exactly one positive number.
 * @author Gregory Morse
 */
public class A367612 extends FilterSequence {

  /** Construct the sequence. */
  public A367612() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.subtract(Z.valueOf(n.toString().charAt(0) - '0')).subtract(n
        .subtract(Z.valueOf(n.toString().charAt(0) - '0')).mod(Z.valueOf(10)).multiply(10))
        .compareTo(Z.valueOf(0)) > 0);
  }
}

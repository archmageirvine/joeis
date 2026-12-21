package irvine.oeis.a264;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A264903 Number of defective parking functions of length 2n and defect n.
 * @author Gregory Morse
 */
public class A264903 extends LambdaSequence {

  /** Construct the sequence. */
  public A264903() {
    super(0, n -> DefectiveParkingFunctions.count(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }
}

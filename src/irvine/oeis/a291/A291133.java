package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291133 Number of defective parking functions of length n and defect seven.
 * @author Gregory Morse
 */
public class A291133 extends LambdaSequence {

  /** Construct the sequence. */
  public A291133() {
    super(8, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 7));
  }
}

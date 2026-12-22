package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291136 Number of defective parking functions of length n and defect ten.
 * @author Gregory Morse
 */
public class A291136 extends LambdaSequence {

  /** Construct the sequence. */
  public A291136() {
    super(11, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 10));
  }
}

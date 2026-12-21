package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291131 Number of defective parking functions of length n and defect five.
 * @author Gregory Morse
 */
public class A291131 extends LambdaSequence {

  /** Construct the sequence. */
  public A291131() {
    super(6, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 5));
  }
}

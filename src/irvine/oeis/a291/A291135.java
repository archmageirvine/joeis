package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291135 Number of defective parking functions of length n and defect nine.
 * @author Gregory Morse
 */
public class A291135 extends LambdaSequence {

  /** Construct the sequence. */
  public A291135() {
    super(10, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 9));
  }
}

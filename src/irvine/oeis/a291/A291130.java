package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291130 Number of defective parking functions of length n and defect four.
 * @author Gregory Morse
 */
public class A291130 extends LambdaSequence {

  /** Construct the sequence. */
  public A291130() {
    super(5, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 4));
  }
}

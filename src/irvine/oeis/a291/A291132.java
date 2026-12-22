package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291132 Number of defective parking functions of length n and defect six.
 * @author Gregory Morse
 */
public class A291132 extends LambdaSequence {

  /** Construct the sequence. */
  public A291132() {
    super(7, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 6));
  }
}

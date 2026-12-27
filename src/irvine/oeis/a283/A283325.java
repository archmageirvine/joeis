package irvine.oeis.a283;

import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A283325 Lengths of runs of successive zeros in A283683.
 * @author Gregory Morse
 */
public class A283325 extends AffineSubsequence {

  /** Construct the sequence. */
  public A283325() {
    super(1, new RunLengthTransform(1, new A283683()), 2, -1);
  }
}

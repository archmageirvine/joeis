package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A230422 Positions of ones in A230410.
 * @author Gregory Morse
 */
public class A230422 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230422() {
    super(1, 0, new A230410(), Z::isOne);
  }
}

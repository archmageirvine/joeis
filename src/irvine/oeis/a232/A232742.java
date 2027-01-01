package irvine.oeis.a232;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a055.A055881;

/**
 * A232742 Numbers n for which the largest m such that (m-1)! divides n is a composite.
 * @author Gregory Morse
 */
public class A232742 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A232742() {
    super(1, 1, new A055881(), v -> !v.add(1).isProbablePrime());
  }
}

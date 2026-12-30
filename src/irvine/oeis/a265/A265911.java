package irvine.oeis.a265;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A265911 One-based column index to array A265345.
 * @author Gregory Morse
 */
public class A265911 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A265911() {
    super(1, new A265910(), x -> x.add(1));
  }
}

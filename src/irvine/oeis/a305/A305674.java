package irvine.oeis.a305;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305674 Indices i such that A305671(i) != A305671(i-1).
 * @author Gregory Morse
 */
public class A305674 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305674() {
    super(1, new PartialSumSequence(1, new A305675()), t -> t.add(1));
  }
}

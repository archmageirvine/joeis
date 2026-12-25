package irvine.oeis.a378;

import irvine.oeis.a377.A377283;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378365 Next prime index after each perfect power, duplicates removed.
 * @author Gregory Morse
 */
public class A378365 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378365() {
    super(1, new A377283(), t -> t.add(1));
  }
}

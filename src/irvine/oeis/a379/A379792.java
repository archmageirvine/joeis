package irvine.oeis.a379;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379792 Sequence Se of the eight sequences defining the blocks of terms in A377091.
 * @author Gregory Morse
 */
public class A379792 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379792() {
    super(new A379790(), k -> k.add(1));
  }
}

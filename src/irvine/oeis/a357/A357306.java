package irvine.oeis.a357;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000032;

/**
 * A357306
 * @author Gregory Morse
 */
public class A357306 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A357306() {
    super(new PrependSequence(new A000032().skip(2), 1, 2));
  }
}

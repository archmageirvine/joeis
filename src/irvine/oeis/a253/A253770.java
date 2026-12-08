package irvine.oeis.a253;

import irvine.oeis.a160.A160120;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253770 Number of ON states after n generations of cellular automaton based on triangles, with diamonds.
 * @author Gregory Morse
 */
public class A253770 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253770() {
    super(new A160120(), v -> v.multiply(6));
  }
}

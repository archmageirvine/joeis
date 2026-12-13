package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;

/**
 * A252904
 * @author Gregory Morse
 */
public class A252904 extends TripleColorOrbitArray {

  /** Construct the sequence. */
  public A252904() {
    super(4, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY);
  }
}

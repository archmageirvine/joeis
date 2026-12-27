package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330108 MM-numbers of MM-normalized multisets of multisets.
 * @author Gregory Morse
 */
public class A330108 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330108() {
    super(Mode.MINIMUM, true, false);
  }
}

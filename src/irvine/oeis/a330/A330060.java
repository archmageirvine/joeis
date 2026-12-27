package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330060 MM-numbers of VDD-normalized multisets of multisets.
 * @author Gregory Morse
 */
public class A330060 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330060() {
    super(Mode.VDD, true, false);
  }
}

package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330104 MM-numbers of brute-force normalized multisets of multisets.
 * @author Gregory Morse
 */
public class A330104 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330104() {
    super(Mode.BRUTE, true, false);
  }
}

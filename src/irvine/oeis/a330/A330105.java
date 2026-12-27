package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330105 MM-number of the brute-force normalization of the multiset of multisets with MM-number n.
 * @author Gregory Morse
 */
public class A330105 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330105() {
    super(Mode.BRUTE, false, false);
  }
}

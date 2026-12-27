package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330061 MM-number of the VDD-normalization of the multiset of multisets with MM-number n.
 * @author Gregory Morse
 */
public class A330061 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330061() {
    super(Mode.VDD, false, false);
  }
}

package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a242.A242420;

/**
 * A243068 Fixed points of A242420.
 * @author Gregory Morse
 */
public class A243068 extends FilterSequence {

  /** Construct the sequence. */
  public A243068() {
    super(1, new A242420(), (k, n) -> n.equals(Z.valueOf(k)));
  }
}

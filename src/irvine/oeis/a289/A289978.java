package irvine.oeis.a289;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a022.A022553;

/**
 * A289978 Triangle read by rows: the multiset transform of the balanced binary Lyndon words (A022553).
 * @author Gregory Morse
 */
public class A289978 extends MultisetComponents {

  /** Construct the sequence. */
  public A289978() {
    super(0, new A022553().skip(1));
  }
}

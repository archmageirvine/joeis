package irvine.oeis.a127;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a002.A002861;

/**
 * A127136 Triangle read by rows: T(n,k) is the number of endofunctions on n objects with k components.
 * @author Gregory Morse
 */
public class A127136 extends MultisetComponents {

  /** Construct the sequence. */
  public A127136() {
    super(1, new A002861().skip());
  }
}

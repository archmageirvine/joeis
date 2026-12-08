package irvine.oeis.a352;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352260 Integers that need 2 iterations of the map x-&gt;A352172(x) to reach 1.
 * @author Gregory Morse
 */
public class A352260 extends FilterSequence {

  /** Construct the sequence. */
  public A352260() {
    super(1, new A000027(), n -> A352172.reachesOne(n, 2));
  }
}

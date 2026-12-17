package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A353175 Base-99 Wieferich pseudoprimes, i.e., composites c such that 99^(c-1) == 1 (mod c^2).
 * @author Georg Fischer
 */
public class A353175 extends FilterSequence {

  /** Construct the sequence. */
  public A353175() {
    super(1, new A002808(), c -> Z.valueOf(99).modPow(c.subtract(1), c.square()).isOne());
  }
}

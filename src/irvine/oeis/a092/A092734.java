package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A092734 Numbers n occurring in binary representation of n*(n+1)/2.
 * @author Gregory Morse
 */
public class A092734 extends FilterSequence {

  /** Construct the sequence. */
  public A092734() {
    super(1, new A000027(), n -> Functions.TRIANGULAR.z(n).toString(2).contains(n.toString(2)));
  }
}

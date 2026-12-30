package irvine.oeis.a344;

import irvine.oeis.FilterSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344384 Prime numbers p such that p-1 or p+1 is a number of least prime signature (A025487).
 * @author Gregory Morse
 */
public class A344384 extends FilterSequence {

  /** Construct the sequence. */
  public A344384() {
    super(1, new UnionSequence(new SimpleTransformSequence(new A025487(), k -> k.subtract(1)), new SimpleTransformSequence(new A025487(), k -> k.add(1))), PRIME);
  }
}

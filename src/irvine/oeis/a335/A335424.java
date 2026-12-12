package irvine.oeis.a335;

import irvine.oeis.a046.A046523;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335424 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A335423(i)) = A046523(A335423(j)) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A335424 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A335424() {
    super(1, new SimpleTransformSequence(1, new A335423(), MemorySequence.cache(1, new A046523())::a));
  }
}

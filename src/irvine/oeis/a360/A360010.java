package irvine.oeis.a360;

import irvine.oeis.a056.A056556;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360010 First part of the n-th weakly decreasing triple of positive integers sorted lexicographically. Each n &gt; 0 is repeated A000217(n) times.
 * @author Gregory Morse
 */
public class A360010 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A360010() {
    super(1, new A056556(), t -> t.add(1));
  }
}

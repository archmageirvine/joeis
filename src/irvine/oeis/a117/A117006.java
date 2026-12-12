package irvine.oeis.a117;

import irvine.oeis.transform.TupleTransformSequence;

/**
 * A117006 A117000(n) + A117001(n).
 * @author Gregory Morse
 */
public class A117006 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A117006() {
    super(1, (n, v) -> v[0].add(v[1]), "", new A117000(), new A117001());
  }
}

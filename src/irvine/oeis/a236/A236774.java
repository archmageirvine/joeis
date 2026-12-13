package irvine.oeis.a236;

import irvine.oeis.transform.TupleTransformSequence;

/**
 * A236774 A236269(n) - A236313(n).
 * @author Gregory Morse
 */
public class A236774 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A236774() {
    super(1, (n, v) -> v[0].subtract(v[1]), "", new A236269(), new A236313());
  }
}

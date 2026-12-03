package irvine.oeis.a401;

import irvine.oeis.DirectSequence;
import irvine.oeis.a124.A124859;
import irvine.oeis.a278.A278226;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A401926 a(n) = A124859(A276086(n)), where A124859 is multiplicative with p^e -&gt; primorial(e), and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A401926 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A401926() {
    super(0, DirectSequence.create(new A124859()), new A278226());
  }
}

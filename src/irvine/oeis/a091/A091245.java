package irvine.oeis.a091;

import irvine.oeis.a001.A001477;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091245 Number of reducible GF(2)[X]-polynomials in range [0,n].
 * @author Gregory Morse
 */
public class A091245 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091245() {
    super(0, new A001477(), new SequenceOrdinals(new A091242())::count);
  }
}

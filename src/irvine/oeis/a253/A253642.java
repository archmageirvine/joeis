package irvine.oeis.a253;

import irvine.oeis.a175.A175064;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253642 Number of ways the perfect power A001597(n) can be written as a^b, with a, b &gt; 1.
 * @author Gregory Morse
 */
public class A253642 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253642() {
    super(1, new A175064(), k -> k.subtract(1));
  }
}

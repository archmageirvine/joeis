package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a094.A094728;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A269837 Irregular triangle read by rows: even terms of A094728(n+1) divided by 4.
 * @author Gregory Morse
 */
public class A269837 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A269837() {
    super(0, new FilterSequence(0, new A094728(), Z::isEven), k -> k.divide(4));
  }
}

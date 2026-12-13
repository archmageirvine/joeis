package irvine.oeis.a394;

import irvine.oeis.a000.A000040;
import irvine.oeis.cons.RapidProductExpansion;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A394702 Decimal expansion of Product_{p prime} (1-1/p^p).
 * @author Gregory Morse
 */
public class A394702 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A394702() {
    super(0, reciprocalSequence(() -> new SimpleTransformSequence(new A000040(), p -> p.pow(p)), k -> true, 1));
  }
}

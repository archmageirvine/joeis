package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Zeckendorf;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138182
 * @author Gregory Morse
 */
public class A138182 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138182() {
    super(1, new A000040(), p -> Functions.FIBONACCI.z(Zeckendorf.encode(p).getLowestSetBit() + 2));
  }
}

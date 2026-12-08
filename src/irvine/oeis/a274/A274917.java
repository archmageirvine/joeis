package irvine.oeis.a274;

import irvine.oeis.a275.A275609;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A274917 Square spiral in which each new term is the least positive integer distinct from its (already assigned) eight neighbors.
 * eight neighbors.
 * @author Gregory Morse
 */
public class A274917 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A274917() {
    super(0, new A275609(), k -> k.add(1));
  }
}

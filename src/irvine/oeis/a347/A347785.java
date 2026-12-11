package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000079;

/**
 * A347785 Number of compositions (ordered partitions) of n into at most 4 powers of 2.
 * @author Gregory Morse
 */
public class A347785 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347785() {
    super(new A000079(), 4);
  }
}

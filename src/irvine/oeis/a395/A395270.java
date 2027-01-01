package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A395270 Numbers that are radicals of abundant numbers.
 * @author Gregory Morse
 */
public class A395270 extends FilterSequence {

  /** Construct the sequence. */
  public A395270() {
    super(1, new A005117(), n -> n.compareTo(Functions.PHI.z(n).multiply2()) > 0);
  }
}

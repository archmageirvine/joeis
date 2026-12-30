package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a396.A396981;

/**
 * A395932 Main diagonal of A396981.
 * @author Gregory Morse
 */
public class A395932 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A395932() {
    super(0, new A396981(), 0, n -> Z.valueOf(2L * n * (n + 1)));
  }
}

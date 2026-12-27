package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.a007.A007895;

/**
 * A373853 Row sums of A373557.
 * @author Gregory Morse
 */
public class A373853 extends A373346 {

  private final A007895 mLength = new A007895();

  /** Construct the sequence. */
  public A373853() {
    mLength.next(); // The empty Zeckendorf representation.
  }

  @Override
  public Z next() {
    // Shifting a Schreier set by one adds its cardinality to its sum.
    return super.next().add(mLength.next());
  }
}

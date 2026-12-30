package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a091.A091191;

/**
 * A378658 a(n) = A337345(A091191(n)), where A337345 is the number of divisors d of n for which A003961(d) &gt; 2*d, and A091191 lists the primitive abundant numbers.
 * @author Gregory Morse
 */
public class A378658 extends A091191 {

  private final A003961 mShift = new A003961();

  @Override
  public Z next() {
    long count = 0;
    for (final Z d : Jaguar.factor(super.next()).divisors()) {
      if (mShift.a(d).compareTo(d.multiply2()) > 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}

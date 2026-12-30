package irvine.oeis.a003;

import irvine.math.z.Z;

/**
 * A003419 Values of m in the discriminant D = 4*m leading to a new minimum of the L-function of the Dirichlet series L(1) = Sum_{k&gt;0} Kronecker(D,k)/k.
 * @author Gregory Morse
 */
public class A003419 extends A003421 {

  private final boolean mUseCache;
  private int mIndex = 0;

  /**
   * Construct the sequence.
   * @param useCache use previously computed records for slow searches
   */
  public A003419(final boolean useCache) {
    super(false);
    mUseCache = useCache;
  }

  /** Construct the sequence. */
  public A003419() {
    this(true);
  }

  @Override
  public Z next() {
    // Only skip searches that exceeded four seconds in direct enumeration.
    if (mUseCache) {
      switch (++mIndex) {
        case 8: return resumeAfter(331427);
        case 10: return resumeAfter(737183);
        case 13: return resumeAfter(1475858);
        case 14: return resumeAfter(2271407);
        case 15: return resumeAfter(3009173);
        case 16: return resumeAfter(5417453);
        default:
          break;
      }
    }
    return super.next();
  }
}

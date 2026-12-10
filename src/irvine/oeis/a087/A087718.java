package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A087718 Semiprimes with greater factor less than twice the smaller factor.
 * @author Sean A. Irvine
 */
public class A087718 extends TwoParameterFormSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A087718(final int offset) {
    super(offset, 1, 1, (a, b) -> {
      if (a > b) {
        return null;
      }
      final Z pa = Functions.PRIME.z(a);
      final Z pb = Functions.PRIME.z(b);
      return pb.compareTo(pa.multiply2()) <= 0 ? pa.multiply(pb) : null;
    });
  }

  /** Construct the sequence. */
  public A087718() {
    this(1);
  }
}

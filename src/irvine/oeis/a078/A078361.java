package irvine.oeis.a078;

import java.util.function.Function;

import irvine.math.group.QuadraticFieldUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a077.A077425;

/**
 * A078361 Minimal positive solution a(n) of Pell equation a(n)^2 - D(n)*b(n)^2 = +4 or -4 with D(n)=A077425(n). The companion sequence is b(n)=A077058(n).
 * @author Gregory Morse
 */
public class A078361 extends Sequence1 {

  private final Sequence mDiscriminants;
  private final boolean mPositive;
  private final Function<Z[], Z> mSelect;

  protected A078361(final Sequence discriminants, final boolean positive, final Function<Z[], Z> select) {
    mDiscriminants = discriminants;
    mPositive = positive;
    mSelect = select;
  }

  /** Construct the sequence. */
  public A078361() {
    this(new A077425(), false, t -> t[0]);
  }

  @Override
  public Z next() {
    final Z d = mDiscriminants.next();
    final Z[] t = QuadraticFieldUtils.fundamentalUnitPair(d);
    if (mPositive && t[0].square().compareTo(d.multiply(t[1].square())) < 0) {
      // Square the unit (u + v sqrt(d))/2 when it has negative norm.
      t[1] = t[0].multiply(t[1]);
      t[0] = t[0].square().add(2);
    }
    return mSelect.apply(t);
  }
}

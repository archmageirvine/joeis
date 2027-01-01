package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A306614 Number of ways to write n as w^2 + (x*(x+1)/2)^2 + (y*(3y+1)/2)^2 + (z*(5z+1)/2)^2, where w,x,y,z are integers with w &gt; 0 and x &gt;= 0.
 * @author Gregory Morse
 */
public class A306614 extends SumRepresentationSequence {

  private static final A001318 PENTAGONAL = new A001318();

  /** Construct the sequence. */
  public A306614() {
    super(1,
      k -> k.add(1).square(),
      k -> Functions.TRIANGULAR.z(k).square(),
      k -> PENTAGONAL.a(k).square(),
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(5).add(k.isEven() ? 1 : -1)).divide2().square();
      });
  }
}

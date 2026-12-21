package irvine.oeis.a403;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008846;
import irvine.oeis.a024.A024365;

/**
 * A403469 a(n) is the least number that is both the area of a primitive Pythagorean triple and the sum of 2*n consecutive hypotenuses of primitive Pythagorean triples (i.e. of members of A008846).
 * @author Sean A. Irvine
 */
public class A403469 extends Sequence1 {

  private final DirectSequence mH = DirectSequence.create(new A008846());
  private final Sequence mAreas = new A024365();
  private final TreeSet<Z> mA = new TreeSet<>();
  private long mN = 0;
  {
    mA.add(mAreas.next());
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    long i = 1;
    while (i <= 2 * mN) {
      sum = sum.add(mH.a(i++));
    }
    long j = 1;
    while (true) {
      while (sum.compareTo(mA.last()) > 0) {
        mA.add(mAreas.next());
      }
      if (mA.contains(sum)) {
        return sum;
      }
      sum = sum.subtract(mH.a(j++)).add(mH.a(i++));
    }
  }
}

/*
# using A008846 and A024365 as lists, e.g. from the b-files
HS:= ListTools:-PartialSums(A008846): nHS:= nops(HS);
f:= proc(n) local i, v;
    if ListTools:-BinarySearch(A024365, HS[2*n]) <> 0 then return HS[2*n] fi;
    for i from 1 to nHS-2*n do
      v:= HS[2*n+i]-HS[i];
      if v > A024365[-1] then return FAIL fi;
      if ListTools:-BinarySearch(A024365, v) <> 0 then return v fi
    od;
    FAIL
end proc:
map(f, [$1..100]);
 */

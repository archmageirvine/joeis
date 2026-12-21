package irvine.oeis.a367;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A367555 Number of zeros (or ones) in each row of the iterates of the Christmas tree pattern map (A367508).
 * @author Gregory Morse
 */
public class A367555 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();

  @Override
  public Z next() {
    return Z.valueOf(Arrays.stream(mPattern.nextRow()).mapToLong(w -> w.chars().filter(c -> c == '1').count()).sum());
  }
}

package irvine.oeis.a104;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A104292 Positive numbers whose Hebrew names do not contain the letter "Shin" (or "Sin").
 * @author Gregory Morse
 */
public class A104292 extends Sequence1 {

  // Every teen and every multiple of ten except forty contains Shin or Sin.
  // The dual forms for two hundred and two thousand are also Shin-free.
  private static final int[] BLOCK = IntStream.range(0, 1000)
    .filter(k -> k / 100 <= 2 || k / 100 == 4)
    .filter(k -> k / 10 % 10 == 0 || k / 10 % 10 == 4)
    .filter(k -> k % 10 <= 1 || k % 10 == 4)
    .toArray();
  private long mN = 0;

  @Override
  public Z next() {
    long n = Math.incrementExact(mN);
    mN = n;
    Z res = Z.valueOf(BLOCK[(int) (n % BLOCK.length)]);
    n /= BLOCK.length;
    final int thousands = (int) (n % (BLOCK.length + 1));
    res = res.add(1000L * (thousands == 2 ? 2 : BLOCK[thousands > 2 ? thousands - 1 : thousands]));
    n /= BLOCK.length + 1;
    Z scale = Z.valueOf(1000000);
    while (n > 0) {
      res = res.add(scale.multiply(BLOCK[(int) (n % BLOCK.length)]));
      scale = scale.multiply(1000);
      n /= BLOCK.length;
    }
    return res;
  }
}

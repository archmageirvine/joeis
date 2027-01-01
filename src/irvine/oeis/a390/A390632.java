package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390632 Decimal expansion of the third smallest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390632 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390632() {
    super(1, Polynomial.create(
      -667760975, -1340669120, 3168630664L, 4152814944L, -7290651924L, 2497326336L, 9476602776L,
      -26458812000L, -1831126986, 43776811584L, -11798515080L, -30883729248L, 13441205772L, 8911202688L,
      -4842490392L, -765275040, 502211745), -0.5, 0.0);
  }
}

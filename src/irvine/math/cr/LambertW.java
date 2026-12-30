package irvine.math.cr;

/**
 * Real principal branch of the Lambert W function.
 * @author Gregory Morse
 */
public final class LambertW {

  private LambertW() { }

  private static final UnaryCrFunction F = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      return x.multiply(x.exp());
    }
  };

  /**
   * Return the solution w of w exp(w) = x with w &gt;= -1.
   * @param x argument greater than -1/e
   * @return principal value
   */
  public static CR principal(final CR x) {
    return F.inverseMonotone(CR.NEG_ONE, x.max(CR.ONE).log().add(1)).execute(x);
  }
}

package irvine.oeis.a398;

/**
 * A398012 Decimal expansion of -Sum_{k&gt;=1} lambda(k) * log(k) / k^2, where lambda is Liouville's function (A008836).
 * @author Gregory Morse
 */
public class A398012 extends A398008 {

  /** Construct the sequence. */
  public A398012() {
    super(0, -1, 1);
  }
}

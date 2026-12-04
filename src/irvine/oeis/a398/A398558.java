package irvine.oeis.a398;

import irvine.oeis.a080.A080035;

/**
 * A398558 Friedman numbers such that there is a representation which uses its digits in reverse order.
 * @author Sean A. Irvine
 */
public class A398558 extends A080035 {

  @Override
  protected String getString(final long n) {
    return new StringBuilder().append(n).reverse().toString();
  }
}
